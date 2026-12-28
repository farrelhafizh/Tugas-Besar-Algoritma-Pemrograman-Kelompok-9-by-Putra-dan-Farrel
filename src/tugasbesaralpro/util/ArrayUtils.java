package tugasbesaralpro.util;
public class ArrayUtils {

    private ArrayUtils() {}
    public static int[] cloneArray(int[] source) {
        return source == null ? null : source.clone();
    }

    public static int[] copyPrefix(int[] source, int length) {
        if (source == null) throw new IllegalArgumentException("source tidak boleh null");
        int limit = Math.max(0, Math.min(length, source.length));
        int[] out = new int[limit];
        System.arraycopy(source, 0, out, 0, limit);
        return out;
    }

    public static int[] reverseCopy(int[] source) {
        if (source == null) throw new IllegalArgumentException("source tidak boleh null");
        int[] out = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            out[i] = source[source.length - 1 - i];
        }
        return out;
    }

    public static boolean isSortedAscending(int[] arr) {
        if (arr == null || arr.length <= 1) return true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}