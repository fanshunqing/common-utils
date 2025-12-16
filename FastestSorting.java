import java.util.Arrays;

public class FastestSorting {
    
    /**
     * 快速排序实现 - 平均时间复杂度 O(n log n)，最坏 O(n^2)
     */
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        // 使用三数取中法选择基准值以优化性能
        int mid = low + (high - low) / 2;
        if (arr[mid] < arr[low]) {
            swap(arr, low, mid);
        }
        if (arr[high] < arr[low]) {
            swap(arr, low, high);
        }
        if (arr[high] < arr[mid]) {
            swap(arr, mid, high);
        }
        
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    /**
     * 归并排序实现 - 时间复杂度稳定为 O(n log n)
     */
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];
        
        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }
    
    /**
     * 混合排序算法 - 结合快速排序、插入排序和堆排序的优点
     * 对于小数组使用插入排序，大数组使用快速排序，防止快排退化时切换到堆排序
     */
    public static void hybridSort(int[] arr, int low, int high) {
        if (high - low < 10) {
            // 小数组使用插入排序
            insertionSort(arr, low, high);
        } else if ((high - low) > 1000) {
            // 大数组可能使用堆排序避免快排最坏情况
            heapSort(arr, low, high);
        } else {
            // 中等大小数组使用改进的快排
            int pivotIndex = partition(arr, low, high);
            hybridSort(arr, low, pivotIndex - 1);
            hybridSort(arr, pivotIndex + 1, high);
        }
    }
    
    /**
     * 插入排序 - 对小数组非常高效
     */
    private static void insertionSort(int[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while (j >= low && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    
    /**
     * 堆排序 - 稳定的 O(n log n) 时间复杂度
     */
    public static void heapSort(int[] arr, int low, int high) {
        int n = high - low + 1;
        
        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, low);
        }
        
        // 逐个提取元素
        for (int i = n - 1; i > 0; i--) {
            swap(arr, low, low + i);
            heapify(arr, i, 0, low);
        }
    }
    
    private static void heapify(int[] arr, int n, int i, int offset) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (left < n && arr[offset + left] > arr[offset + largest]) {
            largest = left;
        }
        
        if (right < n && arr[offset + right] > arr[offset + largest]) {
            largest = right;
        }
        
        if (largest != i) {
            swap(arr, offset + i, offset + largest);
            heapify(arr, n, largest, offset);
        }
    }
    
    /**
     * Java内置的高效排序方法 (基于双轴快排和TimSort的混合算法)
     */
    public static void javaBuiltInSort(int[] arr) {
        Arrays.sort(arr);
    }
    
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    /**
     * 性能测试方法
     */
    public static void performanceTest() {
        int[] sizes = {1000, 10000, 100000};
        
        for (int size : sizes) {
            System.out.println("\n测试数组大小: " + size);
            
            // 测试快速排序
            int[] arr1 = generateRandomArray(size);
            long startTime = System.nanoTime();
            quickSort(arr1, 0, arr1.length - 1);
            long endTime = System.nanoTime();
            System.out.println("快速排序耗时: " + (endTime - startTime) / 1_000_000.0 + " ms");
            
            // 测试归并排序
            int[] arr2 = generateRandomArray(size);
            startTime = System.nanoTime();
            mergeSort(arr2, 0, arr2.length - 1);
            endTime = System.nanoTime();
            System.out.println("归并排序耗时: " + (endTime - startTime) / 1_000_000.0 + " ms");
            
            // 测试混合排序
            int[] arr3 = generateRandomArray(size);
            startTime = System.nanoTime();
            hybridSort(arr3, 0, arr3.length - 1);
            endTime = System.nanoTime();
            System.out.println("混合排序耗时: " + (endTime - startTime) / 1_000_000.0 + " ms");
            
            // 测试Java内置排序
            int[] arr4 = generateRandomArray(size);
            startTime = System.nanoTime();
            javaBuiltInSort(arr4);
            endTime = System.nanoTime();
            System.out.println("Java内置排序耗时: " + (endTime - startTime) / 1_000_000.0 + " ms");
        }
    }
    
    private static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * 10000);
        }
        return arr;
    }
    
    public static void main(String[] args) {
        // 示例演示
        int[] arr = {64, 34, 25, 12, 22, 11, 90, 88, 76, 50, 42};
        System.out.println("原始数组: " + Arrays.toString(arr));
        
        int[] quickSorted = arr.clone();
        quickSort(quickSorted, 0, quickSorted.length - 1);
        System.out.println("快速排序结果: " + Arrays.toString(quickSorted));
        
        int[] mergeSorted = arr.clone();
        mergeSort(mergeSorted, 0, mergeSorted.length - 1);
        System.out.println("归并排序结果: " + Arrays.toString(mergeSorted));
        
        int[] hybridSorted = arr.clone();
        hybridSort(hybridSorted, 0, hybridSorted.length - 1);
        System.out.println("混合排序结果: " + Arrays.toString(hybridSorted));
        
        // 性能测试
        System.out.println("\n=== 性能测试 ===");
        performanceTest();
    }
}