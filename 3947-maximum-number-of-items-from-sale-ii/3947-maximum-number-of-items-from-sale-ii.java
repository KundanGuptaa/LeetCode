class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int[] item : items) {
            freqMap.put(item[0], freqMap.getOrDefault(item[0], 0) + 1);
        }

        Map<Integer, Integer> outDegreeMap = new HashMap<>(freqMap.size());

        if (maxFactor <= 200_000) {
            int[] freq = new int[maxFactor + 1];
            for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
                freq[entry.getKey()] = entry.getValue();
            }
            for (int f : freqMap.keySet()) {
                int count = freq[f] - 1;
                for (int mult = f * 2; mult <= maxFactor; mult += f) {
                    count += freq[mult];
                }
                outDegreeMap.put(f, count);
            }
        } else {
            List<Integer> uniqueFactors = new ArrayList<>(freqMap.keySet());
            for (int f : uniqueFactors) {
                int count = freqMap.get(f) - 1;
                for (int g : uniqueFactors) {
                    if (f != g && g % f == 0) {
                        count += freqMap.get(g);
                    }
                }
                outDegreeMap.put(f, count);
            }
        }
        List<int[]> itemBundles = new ArrayList<>(n);
        for (int[] item : items) {
            int outDegree = outDegreeMap.get(item[0]);
            if (outDegree > 0) {
                itemBundles.add(new int[]{item[1], outDegree});
            }
        }
        Collections.sort(itemBundles, (a, b) -> Integer.compare(a[0], b[0]));
        long maxTotal = budget / minPrice;
        long currentCost = 0;
        long bonusCopies = 0;
        for (int[] bundle : itemBundles) {
            long price = bundle[0];
            long available = bundle[1];
            if (currentCost + price > budget) {
                break;
            }
            long canBuy = Math.min(available, (budget - currentCost) / price);
            currentCost += canBuy * price;
            bonusCopies += canBuy;
            long extraSingleCopies = (budget - currentCost) / minPrice;
            maxTotal = Math.max(maxTotal, bonusCopies * 2 + extraSingleCopies);
        }
        return (int) maxTotal;
    }
}