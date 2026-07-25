import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import java.util.Arrays;
import java.util.Random;

import static org.junit.Assert.*;

/**
 * BubbleSort 算法的 JUnit 测试类
 * 覆盖正常场景、边界场景、异常场景
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class BubbleSortTest {

    private final Random random = new Random();

    // ==================== int[] 版本测试 ====================

    /**
     * 测试：正常乱序数组排序
     */
    @Test
    public void testSortInt_NormalArray() {
        int[] arr = {5, 2, 8, 3, 1, 9, 4, 7, 6};
        int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        BubbleSort.sort(arr);

        assertArrayEquals("排序后的数组应与预期一致", expected, arr);
    }

    /**
     * 测试：已有序的数组 —— 利用 swapped 优化提前退出
     */
    @Test
    public void testSortInt_AlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSort.sort(arr);

        assertArrayEquals("已有序数组排序后应保持不变", expected, arr);
    }

    /**
     * 测试：完全逆序的数组 —— 最坏情况
     */
    @Test
    public void testSortInt_ReverseSorted() {
        int[] arr = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        BubbleSort.sort(arr);

        assertArrayEquals("逆序数组应被正确排序", expected, arr);
    }

    /**
     * 测试：包含重复元素的数组
     */
    @Test
    public void testSortInt_WithDuplicates() {
        int[] arr = {4, 2, 4, 1, 2, 3, 1};
        int[] expected = {1, 1, 2, 2, 3, 4, 4};

        BubbleSort.sort(arr);

        assertArrayEquals("包含重复元素的数组应被正确排序", expected, arr);
    }

    /**
     * 测试：所有元素相同的数组
     */
    @Test
    public void testSortInt_AllSameElements() {
        int[] arr = {7, 7, 7, 7, 7};
        int[] expected = {7, 7, 7, 7, 7};

        BubbleSort.sort(arr);

        assertArrayEquals("全相同元素数组排序后应保持不变", expected, arr);
    }

    /**
     * 测试：单元素数组
     */
    @Test
    public void testSortInt_SingleElement() {
        int[] arr = {42};
        int[] expected = {42};

        BubbleSort.sort(arr);

        assertArrayEquals("单元素数组排序后应保持不变", expected, arr);
    }

    /**
     * 测试：空数组
     */
    @Test
    public void testSortInt_EmptyArray() {
        int[] arr = {};

        BubbleSort.sort(arr);

        assertEquals("空数组长度应仍为 0", 0, arr.length);
    }

    /**
     * 测试：null 数组 —— 不应抛出异常
     */
    @Test
    public void testSortInt_NullArray() {
        try {
            BubbleSort.sort((int[]) null);
            // 不抛异常即为通过
        } catch (Exception e) {
            fail("null 数组不应抛出异常，但抛出了: " + e.getMessage());
        }
    }

    /**
     * 测试：包含负数的数组
     */
    @Test
    public void testSortInt_WithNegativeNumbers() {
        int[] arr = {-3, 5, -1, 0, 8, -7, 2};
        int[] expected = {-7, -3, -1, 0, 2, 5, 8};

        BubbleSort.sort(arr);

        assertArrayEquals("包含负数的数组应被正确排序", expected, arr);
    }

    /**
     * 测试：大数组排序（压力测试）
     */
    @Test
    public void testSortInt_LargeArray() {
        int size = 10000;
        int[] arr = new int[size];
        int[] expected = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(100000);
            expected[i] = arr[i];
        }

        long start = System.currentTimeMillis();
        BubbleSort.sort(arr);
        long cost = System.currentTimeMillis() - start;

        Arrays.sort(expected);

        assertArrayEquals("大数组排序结果应与系统排序一致", expected, arr);
        System.out.println("大数组排序耗时 (" + size + " 个元素): " + cost + " ms");
    }

    /**
     * 测试：排序不改变原数组的元素集合（长度和内容完整）
     */
    @Test
    public void testSortInt_ElementIntegrity() {
        int[] arr = {5, 2, 8, 3, 1};
        int sumBefore = 0;
        for (int v : arr) sumBefore += v;

        BubbleSort.sort(arr);

        int sumAfter = 0;
        for (int v : arr) sumAfter += v;

        assertEquals("排序前后元素总和应一致", sumBefore, sumAfter);
        assertEquals("排序前后长度应一致", 5, arr.length);
    }

    // ==================== 泛型 <T extends Comparable<T>> 版本测试 ====================

    /**
     * 测试：String 数组排序
     */
    @Test
    public void testSortGeneric_StringArray() {
        String[] arr = {"banana", "apple", "cherry", "date"};
        String[] expected = {"apple", "banana", "cherry", "date"};

        BubbleSort.sort(arr);

        assertArrayEquals("字符串数组应按字母顺序排列", expected, arr);
    }

    /**
     * 测试：Integer 数组排序
     */
    @Test
    public void testSortGeneric_IntegerArray() {
        Integer[] arr = {9, 3, 7, 1, 5};
        Integer[] expected = {1, 3, 5, 7, 9};

        BubbleSort.sort(arr);

        assertArrayEquals("Integer 数组应升序排列", expected, arr);
    }

    /**
     * 测试：泛型版本 —— 单元素
     */
    @Test
    public void testSortGeneric_SingleElement() {
        String[] arr = {"hello"};
        String[] expected = {"hello"};

        BubbleSort.sort(arr);

        assertArrayEquals("单元素泛型数组排序后应保持不变", expected, arr);
    }

    /**
     * 测试：泛型版本 —— null 数组
     */
    @Test
    public void testSortGeneric_NullArray() {
        try {
            BubbleSort.sort((String[]) null);
        } catch (Exception e) {
            fail("泛型版本 null 数组不应抛出异常，但抛出了: " + e.getMessage());
        }
    }

    /**
     * 测试：泛型版本 —— 已有序 String 数组
     */
    @Test
    public void testSortGeneric_AlreadySortedStrings() {
        String[] arr = {"a", "b", "c", "d"};
        String[] expected = {"a", "b", "c", "d"};

        BubbleSort.sort(arr);

        assertArrayEquals("已有序的字符串数组排序后应保持不变", expected, arr);
    }

    // ==================== main 入口（可直接运行查看结果） ====================

    public static void main(String[] args) {
        System.out.println("===== BubbleSort 手动测试 =====\n");

        // 1. int[] 正常排序
        int[] nums = {5, 2, 8, 3, 1, 9, 4, 7, 6};
        System.out.println("int[] 排序前: " + Arrays.toString(nums));
        BubbleSort.sort(nums);
        System.out.println("int[] 排序后: " + Arrays.toString(nums));

        // 2. 已有序
        int[] sorted = {1, 2, 3, 4, 5};
        System.out.println("\n已有序排序前: " + Arrays.toString(sorted));
        BubbleSort.sort(sorted);
        System.out.println("已有序排序后: " + Arrays.toString(sorted));

        // 3. 包含负数
        int[] neg = {-3, 5, -1, 0, 8, -7, 2};
        System.out.println("\n负数排序前: " + Arrays.toString(neg));
        BubbleSort.sort(neg);
        System.out.println("负数排序后: " + Arrays.toString(neg));

        // 4. 空数组
        int[] empty = {};
        System.out.println("\n空数组排序前: " + Arrays.toString(empty));
        BubbleSort.sort(empty);
        System.out.println("空数组排序后: " + Arrays.toString(empty));

        // 5. null
        System.out.println("\nnull 数组测试（不应抛异常）:");
        BubbleSort.sort((int[]) null);
        System.out.println("null 数组测试通过 ✓");

        // 6. 泛型 String
        String[] strs = {"banana", "apple", "cherry", "date"};
        System.out.println("\nString[] 排序前: " + Arrays.toString(strs));
        BubbleSort.sort(strs);
        System.out.println("String[] 排序后: " + Arrays.toString(strs));

        // 7. 泛型 null
        System.out.println("\nnull 泛型数组测试（不应抛异常）:");
        BubbleSort.sort((String[]) null);
        System.out.println("null 泛型数组测试通过 ✓");

        System.out.println("\n===== 所有手动测试通过 =====");
    }
}
