package challenges.frauddetection2;

import java.util.*;
/**
 * Challenge 2: Transaction Fraud Detection
 *
 * A banking system needs to identify suspicious users based on
 * a list of financial transactions.
 *
 * Each transaction has the following format:
 *
 * transactionId,userId,country,amount
 *
 * A user is considered suspicious if ALL the following
 * conditions are met:
 *
 * 1. The user has made at least 3 distinct transactions.
 * 2. The user has made transactions in at least 2 different countries.
 * 3. The total transaction amount is strictly greater than 1000.
 *
 * Rules:
 * - Transactions may appear in any order.
 * - Duplicate transactions must be counted only once.
 * - Transactions are uniquely identified by transactionId.
 * - Each suspicious user must appear only once in the result.
 * - The order of the resulting user IDs does not matter.
 *
 * Implement:
 *
 * List<String> findSuspiciousUsers(List<String> transactions)
 *
 * Example:
 *
 * Input:
 * "tx1,user1,ES,500"
 * "tx2,user1,FR,400"
 * "tx3,user1,ES,200"
 * "tx3,user1,ES,200"
 * "tx4,user2,ES,800"
 * "tx5,user2,FR,500"
 *
 * Expected output:
 * [user1]
 *
 * Explanation:
 * - user1: 3 distinct transactions, 2 countries, total amount 1100.
 * - user2: 2 distinct transactions, 2 countries, total amount 1300.
 *
 * Only user1 satisfies all three conditions.
 */

public class TransactionFraudDetection {

    public static void main(String[] args) {

        List<String> transactions1 = List.of(
                "tx1,user1,ES,500",
                "tx2,user2,ES,300",
                "tx3,user1,FR,400",
                "tx4,user3,DE,1200",
                "tx5,user1,ES,200",
                "tx6,user2,FR,300",
                "tx7,user2,ES,400",
                "tx8,user3,DE,500",
                "tx9,user3,DE,300",
                "tx10,user4,ES,800",
                "tx11,user4,FR,500",
                "tx12,user5,ES,600",
                "tx13,user5,FR,500",
                "tx12,user5,ES,600",
                "tx14,user6,ES,400",
                "tx15,user6,IT,400",
                "tx16,user6,FR,500"
        );

        List<String> transactions2 = List.of(
                "tx1,user1,ES,400",
                "tx2,user1,FR,300",
                "tx3,user1,ES,200",
                "tx1,user1,ES,400"
        );

        List<String> result1 = findSuspiciousUsers(transactions1);
        System.out.println("**** Result1: " + result1 + " ******");

        List<String> result2 = findSuspiciousUsers(transactions2);
        System.out.println("**** Result2: " + result2 + " ******");
    }

    public static List<String> findSuspiciousUsers(List<String> transactions) {
        Set<String> usersWithAtLEast3tx = getUserListWithAtLeast3Tx(transactions);
        return  getUserListWithAtLeast2CountriesAndMore1000(transactions, usersWithAtLEast3tx);
    }

    private static List<String> getUserListWithAtLeast2CountriesAndMore1000(List<String> transactions, Set<String> usersWithAtLEast3tx) {
        List<String> userIds = new ArrayList<>();

        Map<String, Map<String, Long>> userIdCountryAmountMap = new HashMap<>();

        Set<String> processedTxSet = new HashSet<>();
        for (String transactionLine : transactions) {
            String[] tx = transactionLine.split(",");

            String txId = tx[0];
            String userId = tx[1];
            String country = tx[2];
            long amount = Long.parseLong(tx[3]);

            if (!usersWithAtLEast3tx.contains(userId)) {
                continue;
            }

            if (!processedTxSet.add(txId)) {
                continue;
            }

            Map<String, Long> countryAmountMap = userIdCountryAmountMap.computeIfAbsent(userId , key -> new HashMap<>());

            countryAmountMap.merge(country, amount, (oldAmount, newAmount) -> Math.addExact(oldAmount,newAmount));

        }

        for (Map.Entry<String, Map<String, Long>> userIdCountryAmount : userIdCountryAmountMap.entrySet()) {

            if (userIdCountryAmount.getValue().size() >= 2) {
                long totalAmount = 0L;

                Map<String, Long> countryAmount = userIdCountryAmount.getValue();

                for (Long amount : countryAmount.values()){
                    totalAmount = Math.addExact(totalAmount,amount);
                }
                if (totalAmount > 1000L) {
                    userIds.add(userIdCountryAmount.getKey());
                }
            }
        }

        System.out.println("getUserListWithAtLeast2CountriesAndMore1000" + userIds);
        return userIds;

    }


    private static Set<String> getUserListWithAtLeast3Tx(List<String> transactions) {
        Set<String> userIds = new HashSet<>();

        //Ha realizado al menos 3 transacciones.

        Map<String, Set<String>> userIdTxsMap = new HashMap<>();

        for (String transactionLine : transactions) {
            String[] tx = transactionLine.split(",");

            String txId = tx[0];
            String userId = tx[1];

            Set<String> txSet  =  userIdTxsMap.computeIfAbsent(userId, key -> new HashSet<>());
            txSet.add(txId);
        }

        for (Map.Entry<String, Set<String>> userIdTx : userIdTxsMap.entrySet()) {

            if (userIdTx.getValue().size() >= 3) {
                userIds.add(userIdTx.getKey());
            }
        }
        System.out.println("getUserListWithAtLeast3Tx" + userIds);
        return userIds;

    }

}

