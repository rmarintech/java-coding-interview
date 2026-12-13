package challenges.loananalysis1;

import java.util.*;

/**
 * Challenge 01 - Cross-Log Loan Analysis
 *
 * Given two transaction logs, identify users who:
 *
 * 1. Appear in both logs.
 * 2. Have at least two distinct loan types across both logs.
 *
 * Input format:
 * date,loanType,userId,amount
 *
 * Expected output:
 * [uuid1, uuid2] (in any order)
 *
 * Key concepts:
 * - HashMap and HashSet
 * - Set intersection
 * - Data grouping
 * - Cross-dataset analysis
 *
 * Time complexity: O(n + m)
 * Space complexity: O(n + m)
 *
 * Where n and m are the number of entries in each log,
 * assuming bounded record lengths and average hash operations.
 */

public class CrossLogLoanAnalysis {

    public static void main(String[] args) {

        List<String> logA = List.of(
                "2005-03-01,transfer,uuid1,500",
                "2005-03-01,car,uuid2,300",
                "2005-03-01,pay,uuid3,200",
                "2005-03-01,car,uuid1,400"
        );

        List<String> logB = List.of(
                "2005-03-02,pay,uuid3,200",
                "2005-03-02,truck,uuid1,500",
                "2005-03-02,car,uuid2,300",
                "2005-03-02,pay,uuid2,200",
                "2005-03-02,transfer,uuid1,400"
        );


        // usuarios en ambos logs
        // y
        // 2 o más loanTypes

        Set<String> usersInBothLogsSet = usersInBothLogsSet(logA, logB);

        Map<String, Set<String>> userLoansMap = getUserLoansMap(logA, logB);

        List <String> usersInBothLogsWithMultipleLoanTypesList = getUsersInBothLogsWithMultipleLoanTypesList(usersInBothLogsSet,userLoansMap);

        System.out.println("Result: " + usersInBothLogsWithMultipleLoanTypesList);
    }

    public static List<String> getUsersInBothLogsWithMultipleLoanTypesList (Set<String> usersInBothLogsSet, Map<String, Set<String>> userLoansMap){

        List <String> usersInBothLogsWithMultipleLoanTypesList = new ArrayList<>();

        for (String userId : usersInBothLogsSet){
            if(userLoansMap.containsKey(userId)){
                Set<String> loanTypesSet = userLoansMap.get(userId);
                if (loanTypesSet.size()>=2){
                    usersInBothLogsWithMultipleLoanTypesList.add(userId);
                }
            }
        }

        return usersInBothLogsWithMultipleLoanTypesList;


    }

    public static Map<String, Set<String>> getUserLoansMap(List<String> logA, List<String> logB) {

        Map<String, Set<String>> userLoansMap = new HashMap<>();

        for (String logALine : logA) {
            String[] line = logALine.split(",");
            String userId = line[2];
            String loanType = line[1];

            if (userLoansMap.containsKey(userId)) {
                userLoansMap.get(userId).add(loanType);
            } else {
                Set<String> value = new HashSet<>();
                value.add(loanType);
                userLoansMap.put(userId, value);
            }
        }

        for (String logBLine : logB) {
            String[] line = logBLine.split(",");
            String userId = line[2];
            String loanType = line[1];

            if (userLoansMap.containsKey(userId)) {
                userLoansMap.get(userId).add(loanType);

            } else {
                Set<String> value = new HashSet<>();
                value.add(loanType);
                userLoansMap.put(userId, value);
            }
        }
        System.out.println("userLoansMap: "+ userLoansMap);

        return userLoansMap;

    }

    public static Set<String> usersInBothLogsSet(List<String> logA, List<String> logB) {


        Set<String> usersInLogASet = new HashSet<>();
        for (String logALine : logA) {
            String[] line = logALine.split(",");
            String userId = line[2];
            usersInLogASet.add(userId);
        }
        Set<String> usersInLogBSet = new HashSet<>();
        for (String logBLine : logB) {
            String[] line = logBLine.split(",");
            String userId = line[2];
            usersInLogBSet.add(userId);
        }

        Set<String> usersInBothLogsSet = new HashSet<>();
        for (String userId : usersInLogASet) {
            if (usersInLogBSet.contains(userId)) {
                usersInBothLogsSet.add(userId);
            }
        }

        System.out.println("usersInBothLogsSet: "+usersInBothLogsSet);
        return usersInBothLogsSet;
    }
}
