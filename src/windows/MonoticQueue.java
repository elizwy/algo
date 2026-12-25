package windows;

import java.util.LinkedList;

class MonoticQueue {
        private LinkedList<Integer> maxQueue = new LinkedList();
        private LinkedList<Integer> minQueue = new LinkedList();


        public void push(int number) {
            while (!maxQueue.isEmpty() && maxQueue.getLast() < number) {
                maxQueue.pollLast();
            }
            maxQueue.addLast(number);

            while (!minQueue.isEmpty() && minQueue.getLast() > number) {
                minQueue.pollLast();
            }
            minQueue.addLast(number);

        }

        public void pop(int number) {
            if (maxQueue.getFirst() == number) {
                maxQueue.pollFirst();
            }

            if (minQueue.getFirst() == number) {
                minQueue.pollFirst();
            }
        }

        public int getMax() {
            return maxQueue.getFirst();
        }

        public int getMin() {
            return minQueue.getFirst();
        }
    }