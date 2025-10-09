package demo;

import java.util.*;

public class huawei3 {

    public static void main(String[] args) {

        int n = 0;
        int[][] matrix;

        Scanner scanner = new Scanner(System.in);
        n = scanner.nextInt();
        matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int i1 = 0; i1 < n; i1++) {
                matrix[i][i1] = scanner.nextInt();
            }
        }
        scanner.nextLine();
        String capits = scanner.nextLine();
        String[] cap = capits.split("\\s+");
        int errorNode = scanner.nextInt();
        int errorMessage = scanner.nextInt();


        // 计算其余各个节点到故障节点的最短距离
        Set<Integer> visited = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();


        if (n == 0) {
            System.out.println("");
            return;
        }



        for (int i = 0; i < n; i++) {
            if (matrix[errorNode][i] == -1 || visited.contains(i)) {
                continue;
            }
            map.put(matrix[errorNode][i], i);
        }
        int sumCap = 0;

        visited.add(errorNode);

        List<Integer> leaveNodes = new ArrayList<>();
        while (visited.size() != n) {
            int nextNode = -1;
            int minLength = Integer.MAX_VALUE;

            // 找到下一个距离最短的点
            Set<Integer> set = map.keySet();
            for (Integer integer : set) {
                if (integer<=minLength && !visited.contains(map.get(integer))) {

                    if (minLength == integer) {
                        if (map.get(integer) < nextNode) {
                            nextNode = map.get(integer);
                            minLength = integer;
                        }
                    }

                    nextNode = map.get(integer);
                    minLength = integer;
                }
            }

            // 将该点加入逃生点，更新该点到其他点的距离
            if (nextNode != -1) {
                map.remove(minLength);
                leaveNodes.add(nextNode);
                sumCap += Integer.parseInt(cap[nextNode]);
                if (sumCap >= errorMessage) {
                    break;
                }
                // 设为已经访问
                visited.add(nextNode);
                // 更新到其他点的距离
                for (int i = 0; i < n; i++) {
                    if (matrix[nextNode][i] != -1 && !visited.contains(i)) {
                        int newLen = matrix[nextNode][i] + minLength;
                        if (map.containsKey(i)) {
                            Integer integer = map.get(i);
                            int min = Math.min(integer, newLen);
                            map.put(newLen, i);
                        } else {
                            map.put(newLen, i);
                        }
                    }
                }
            }

        }
        String result = "";

        for (int i = 0; i < leaveNodes.size(); i++) {
            result += leaveNodes.get(i) + " ";
        }
        System.out.println(result.trim());

    }
}
