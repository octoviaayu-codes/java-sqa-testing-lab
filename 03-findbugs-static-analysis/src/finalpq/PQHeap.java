package finalpq;

public class PQHeap {

    public static void BuildMaxHeap(Job[] arr) throws ArrayIndexOutOfBoundsException {
        for (int i = (int) Math.floor(arr.length); i > 0; i--) {
            MaxHeapify(arr, i);
        }
    }

    public static void MaxHeapify(Job[] arr, int i) {
        Job temp = new Job();
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int largest = i;

        if (left < arr.length && arr[left].priority > arr[largest].priority) {
            largest = left;
        }
        if (right < arr.length && arr[right].priority > arr[largest].priority) {
            largest = right;
        }

        if (right < arr.length && arr[right].priority == arr[largest].priority) {
            int c1 = arr[right].count;
            int c2 = arr[largest].count;
            if (c1 < c2) {
                largest = right;
            }
        }

        if (left < arr.length && arr[left].priority == arr[largest].priority) {
            int c3 = arr[left].count;
            int c4 = arr[largest].count;
            if (c3 < c4) {
                largest = left;
            }
        }

        if (largest != i) {
            temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            MaxHeapify(arr, largest);
        }
    }

    public static String HeapMaximum(Job[] arr) {
        System.out.println("Maximum key is:" + arr[0].priority);
        return arr[0].job;
    }

    public static Job HeapExtractMaximum(Job[] arr) {
        if (arr.length - 1 < 1) {
            System.out.println("ERROR heap underflow");
        }
        Job max;
        max = arr[0];
        arr[0] = arr[arr.length - 1];
        MaxHeapify(arr, 0);
        return max;
    }
}

