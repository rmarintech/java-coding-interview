package challenges.sessionanalyzer3;

import java.util.*;
import java.time.*;

/**
 * Challenge 3: User Session Analyzer
 *
 * A system records user LOGIN and LOGOUT events.
 * The goal is to identify active users based on their
 * completed sessions and total session duration.
 *
 * Each event has the following format:
 *
 * eventId,userId,eventType,timestamp
 *
 * Event types:
 * - LOGIN
 * - LOGOUT
 *
 * A user is considered active if ALL the following
 * conditions are met:
 *
 * 1. The user has completed at least 2 valid sessions.
 * 2. The total duration of valid sessions is at least 60 minutes.
 *
 * Rules:
 * - Events may appear in any chronological order.
 * - Duplicate events must be ignored based on eventId.
 * - Events must be processed chronologically for each user.
 * - A valid session starts with LOGIN and ends with LOGOUT.
 * - A LOGOUT without a previous active LOGIN must be ignored.
 * - A LOGIN while the user is already logged in must be ignored.
 * - Incomplete sessions must not be counted.
 * - Each active user must appear only once in the result.
 *
 * Sorting criteria:
 * 1. Total session duration in descending order.
 * 2. User ID in ascending order in case of a tie.
 *
 * Implement:
 *
 * List<String> findActiveUsers(List<String> events)
 *
 * Example:
 *
 * Input:
 * "e1,user1,LOGIN,2026-01-01T09:00:00"
 * "e2,user1,LOGOUT,2026-01-01T09:40:00"
 * "e3,user1,LOGIN,2026-01-01T11:00:00"
 * "e4,user1,LOGOUT,2026-01-01T11:30:00"
 * "e5,user2,LOGIN,2026-01-01T10:00:00"
 * "e6,user2,LOGOUT,2026-01-01T11:30:00"
 *
 * Expected output:
 * [user1]
 *
 * Explanation:
 * - user1: 2 valid sessions, 70 minutes.
 * - user2: 1 valid session, 90 minutes.
 *
 * Only user1 satisfies both conditions.
 */

public class UserSessionAnalyzer {

    public static void main(String[] args) {

        List<String> events = List.of(
                "e1,user1,LOGIN,2026-01-01T09:00:00",
                "e2,user2,LOGIN,2026-01-01T10:00:00",
                "e3,user1,LOGOUT,2026-01-01T09:40:00",
                "e4,user3,LOGOUT,2026-01-01T09:00:00",
                "e5,user1,LOGIN,2026-01-01T11:00:00",
                "e6,user2,LOGOUT,2026-01-01T11:30:00",
                "e7,user1,LOGOUT,2026-01-01T11:30:00",
                "e8,user3,LOGIN,2026-01-01T12:00:00",
                "e9,user3,LOGIN,2026-01-01T12:10:00",
                "e10,user3,LOGOUT,2026-01-01T12:40:00",
                "e11,user3,LOGIN,2026-01-01T14:00:00",
                "e12,user3,LOGOUT,2026-01-01T14:30:00",
                "e13,user4,LOGIN,2026-01-01T08:00:00",
                "e14,user4,LOGOUT,2026-01-01T08:20:00",
                "e15,user4,LOGIN,2026-01-01T09:00:00",
                "e16,user4,LOGOUT,2026-01-01T09:20:00",
                "e17,user5,LOGOUT,2026-01-01T10:45:00",
                "e18,user5,LOGIN,2026-01-01T10:00:00",
                "e19,user5,LOGIN,2026-01-01T12:00:00",
                "e20,user5,LOGOUT,2026-01-01T12:45:00",
                "e20,user5,LOGOUT,2026-01-01T12:45:00",
                "e21,user6,LOGIN,2026-01-01T08:00:00",
                "e22,user6,LOGOUT,2026-01-01T09:30:00",
                "e23,user6,LOGIN,2026-01-01T10:00:00",
                "e24,user7,LOGIN,2026-01-01T08:00:00",
                "e25,user7,LOGOUT,2026-01-01T08:30:00",
                "e26,user7,LOGIN,2026-01-01T09:00:00",
                "e27,user7,LOGOUT,2026-01-01T09:30:00"
        );

        List<String> result = findActiveUsers(events);

        System.out.println("Result: " + result);
    }

    public static List<String> findActiveUsers(List<String> events) {

        // TODO:
        //  usuarios que hayan acumulado al menos 60 minutos de sesión
        //  y
        //  hayan completado al menos 2 sesiones válidas.


        List<String> notDuplicatedEvents = getEventosNoDuplicados(events);


        Map<String, List<String>> userIdTimeStatusMap = getUserIdStatusTimeMapSortedByTime(notDuplicatedEvents);

        Map<String, List<String>> validUserIdTimeStatusMap = eliminateIncorrectStatusLines(userIdTimeStatusMap);

        return  getActiveUsers(validUserIdTimeStatusMap);
    }

    private static List<String> getActiveUsers(Map<String, List<String>> validUserIdTimeStatusMap) {

        Map<String, Long> userIdTotalTimeMap = new HashMap<>();

        for (Map.Entry<String, List<String>> validUserIdTimeStatusEntry : validUserIdTimeStatusMap.entrySet()) {

            if (validUserIdTimeStatusEntry.getValue().size() < 4) {
                continue;
            }

            long totalSecs = 0L;

            List<String> sessionList = validUserIdTimeStatusEntry.getValue();

            LocalDateTime initTime = null;
            LocalDateTime endTime = null;

            for (String sessionLine : sessionList) {


                String[] session = sessionLine.split(",");

                String sessionTime = session[0];
                String status = session[1];


                if (status.equals("LOGIN")) {
                    initTime = LocalDateTime.parse(sessionTime);
                } else if (status.equals("LOGOUT") && initTime != null) {
                    endTime = LocalDateTime.parse(sessionTime);

                    Duration duration = Duration.between(initTime, endTime);

                    totalSecs = Math.addExact(totalSecs, duration.getSeconds());

                    initTime = null;
                    endTime = null;
                }
            }

            if (totalSecs < 3600) {
                continue;
            }

            userIdTotalTimeMap.put(validUserIdTimeStatusEntry.getKey(), totalSecs);

        }

        List<String> userIdSortedByTimeDescUserIdAsc = new ArrayList<>(userIdTotalTimeMap.keySet());


        userIdSortedByTimeDescUserIdAsc.sort((key1, key2) -> {
                    Long time2 = userIdTotalTimeMap.get(key2);
                    Long time1 = userIdTotalTimeMap.get(key1);
                    int result = time2.compareTo(time1);
                    if (result == 0) {
                        result = key1.compareTo(key2);
                    }
                    return result;
                }
        );


        return userIdSortedByTimeDescUserIdAsc;
    }

    private static Map<String, List<String>> eliminateIncorrectStatusLines(Map<String, List<String>> userIdTimeStatusMap) {

        for (Map.Entry<String, List<String>> userIdTimeStatusEntry : userIdTimeStatusMap.entrySet()) {

            List <String> validStatusLinesList = new ArrayList<>();
            List<String> timeStatusLineList = userIdTimeStatusEntry.getValue();

            boolean loggedIn = false;
            for (String timeStatusLine : timeStatusLineList) {

                String[] timeStatus = timeStatusLine.split(",");

                String time = timeStatus[0];
                String status = timeStatus[1];

                if (!loggedIn && status.equals("LOGIN")) {
                    loggedIn = true;
                    validStatusLinesList.add(timeStatusLine);
                    continue;
                }

                if (loggedIn && status.equals("LOGOUT")) {
                    loggedIn = false;
                    validStatusLinesList.add(timeStatusLine);
                    continue;
                }

                //invalid LOGIN
                if (loggedIn && status.equals("LOGIN")) {
                    //timeStatusLineList.remove(timeStatusLine);
                    continue;
                }

                //invalid LOGOUT
                if (!loggedIn && status.equals("LOGOUT")) {
                   // timeStatusLineList.remove(timeStatusLine);
                    continue;
                }
            }

            if (validStatusLinesList.size() % 2 != 0) {
                validStatusLinesList.removeLast();
            }

            userIdTimeStatusMap.replace(userIdTimeStatusEntry.getKey(),validStatusLinesList);
        }


        for (List<String> timeStatusLine : userIdTimeStatusMap.values()) {
            System.out.println("timeStatusLine: " + timeStatusLine);
        }

        return userIdTimeStatusMap;

    }

    private static List<String> getEventosNoDuplicados(List<String> events) {

        List<String> notDuplicatedEvents = new ArrayList<>();

        Set<String> eventIdSet = new HashSet<>();

        for (String eventLine : events) {
            //"e27,user7,LOGOUT,2026-01-01T09:30:00"
            String[] event = eventLine.split(",");

            String eventId = event[0];

            if (eventIdSet.add(eventId)) {
                notDuplicatedEvents.add(eventLine);
            }
        }

        // System.out.println("eventsNotDuplicated: " + notDuplicatedEvents);
        return notDuplicatedEvents;
    }

    private static Map<String, List<String>> getUserIdStatusTimeMapSortedByTime(List<String> notDuplicatedEvents) {

        Map<String, List<String>> userIdTimeStatusMap = new HashMap<>();
        for (String eventLine : notDuplicatedEvents) {

            //"e27,user7,LOGOUT,2026-01-01T09:30:00"
            String[] event = eventLine.split(",");

            String userId = event[1];
            String status = event[2];
            String time = event[3];


            if (userIdTimeStatusMap.containsKey(userId)) {
                List<String> timeStatusLine = userIdTimeStatusMap.get(userId);
                timeStatusLine.add(time + "," + status);
                userIdTimeStatusMap.replace(userId, timeStatusLine);
            } else {
                List<String> timeStatusLine = new ArrayList<>();
                timeStatusLine.add(time + "," + status);
                userIdTimeStatusMap.put(userId, timeStatusLine);
            }

        }

        for (List<String> timeStatusLine : userIdTimeStatusMap.values()) {
            timeStatusLine.sort(Comparator.naturalOrder());
        }


        return userIdTimeStatusMap;
    }

}
