import java.util.Scanner;
public class Gioi1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.print("Nhập số cần tìm: ");
        int target = scanner.nextInt();
        int linearResult = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                linearResult = i;
                break;
            }
        }
        if (linearResult != -1) {
            System.out.println("Tìm kiếm tuyến tính: Số " + target + " có tại vị trí " + linearResult);
        } else {
            System.out.println("Tìm kiếm tuyến tính: Không tìm thấy số " + target);
        }
        int binaryResult = -1;
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                binaryResult = mid;
                break;
            }
            if (arr[mid] < target) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        if (binaryResult != -1) {
            System.out.println("Tìm kiếm nhị phân: Số " + target + " có tại vị trí " + binaryResult);
        } else {
            System.out.println("Tìm kiếm nhị phân: Không tìm thấy số " + target);
        }
        scanner.close();
    }
}