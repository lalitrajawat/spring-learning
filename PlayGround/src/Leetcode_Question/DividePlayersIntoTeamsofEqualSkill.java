package Leetcode_Question;

import java.util.HashMap;

class  DividePlayersIntoTeamsofEqualSkill{
    public long dividePlayers(int[] skill) {

        int n = skill.length;

        if (n % 2 != 0) return -1;

        HashMap<Integer, Integer> skillFeq = new HashMap<>();

        long sum = 0;

        for (int num : skill) {
            sum += num;
            skillFeq.put(num, skillFeq.getOrDefault(num, 0) + 1);
        }

        int teamSum = (int) ((2 * sum) / n);

        if ((2 * sum) % n != 0) return -1;

        long chemistry = 0;

        for (int num : skill) {

            if (skillFeq.get(num) == 0) continue;

            int partner = teamSum - num;

            if (!skillFeq.containsKey(partner) || skillFeq.get(partner) == 0) {
                return -1;
            }

            if (num == partner && skillFeq.get(num) < 2) {
                return -1;
            }

            skillFeq.put(num, skillFeq.get(num) - 1);
            skillFeq.put(partner, skillFeq.get(partner) - 1);

            chemistry += (long) num * partner;
        }

        return chemistry;
    }
}