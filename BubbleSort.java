/**
 * 冒泡排序算法实现
 */
public class BubbleSort {

    /**
     * 升序冒泡排序
     *
     * @param arr 待排序的整数数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        // 外层循环控制比较轮数
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 优化标记：本轮是否发生过交换
            // 内层循环进行相邻元素比较并交换
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻两个元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // 如果本轮没有发生交换，说明已经有序，提前结束
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * 泛型版本 —— 支持任意实现了 Comparable 接口的类型
     *
     * @param arr 待排序的数组
     * @param <T> 可比较的类型
     */
    public static <T extends Comparable<T>> void sort(T[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    T temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // 测试
    public static void main(String[] args) {
        int[] nums = {5, 2, 8, 3, 1, 9, 4, 7, 6};
        System.out.println("排序前: " + java.util.Arrays.toString(nums));
        sort(nums);
        System.out.println("排序后: " + java.util.Arrays.toString(nums));

        // 泛型版本测试
        String[] strs = {"banana", "apple", "cherry", "date"};
        System.out.println("\n排序前: " + java.util.Arrays.toString(strs));
        sort(strs);
        System.out.println("排序后: " + java.util.Arrays.toString(strs));
    }
}
