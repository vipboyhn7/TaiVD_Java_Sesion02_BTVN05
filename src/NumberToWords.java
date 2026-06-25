import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== CHƯƠNG TRÌNH ĐỌC SỐ THÀNH CHỮ ===");

        while (true) {
            System.out.print("\nNhập một số từ 100 đến 999 (Nhập 0 để THOÁT): ");

            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();

                if (n == 0) {
                    System.out.println("Đã nhận lệnh thoát. Cảm ơn bạn đã sử dụng chương trình!");
                    break;
                }

                if (n < 100 || n > 999) {
                    System.out.println("Lỗi: Số nhập vào không hợp lệ (Vượt ngoài phạm vi 100-999).");
                } else {
                    int hundreds = n / 100;
                    int tens = (n / 10) % 10;
                    int units = n % 10;

                    String result = "";

                    switch (hundreds) {
                        case 1:
                            result += "Một trăm ";
                            break;
                        case 2:
                            result += "Hai trăm ";
                            break;
                        case 3:
                            result += "Ba trăm ";
                            break;
                        case 4:
                            result += "Bốn trăm ";
                            break;
                        case 5:
                            result += "Năm trăm ";
                            break;
                        case 6:
                            result += "Sáu trăm ";
                            break;
                        case 7:
                            result += "Bảy trăm ";
                            break;
                        case 8:
                            result += "Tám trăm ";
                            break;
                        case 9:
                            result += "Chín trăm ";
                            break;
                    }

                    switch (tens) {
                        case 0:
                            if (units != 0) {
                                result += "lẻ ";
                            }
                            break;
                        case 1:
                            result += "mười ";
                            break;
                        case 2:
                            result += "hai mươi ";
                            break;
                        case 3:
                            result += "ba mươi ";
                            break;
                        case 4:
                            result += "bốn mươi ";
                            break;
                        case 5:
                            result += "năm mươi ";
                            break;
                        case 6:
                            result += "sáu mươi ";
                            break;
                        case 7:
                            result += "bảy mươi ";
                            break;
                        case 8:
                            result += "tám mươi ";
                            break;
                        case 9:
                            result += "chín mươi ";
                            break;
                    }

                    switch (units) {
                        case 0:
                            break;
                        case 1:
                            result += "mốt";
                            break;
                        case 2:
                            result += "hai";
                            break;
                        case 3:
                            result += "ba";
                            break;
                        case 4:
                            result += "bốn";
                            break;
                        case 5:
                            if (tens == 0) {
                                result += "năm";
                            } else {
                                result += "lăm";
                            }
                            break;
                        case 6:
                            result += "sáu";
                            break;
                        case 7:
                            result += "bảy";
                            break;
                        case 8:
                            result += "tám";
                            break;
                        case 9:
                            result += "chín";
                            break;
                    }

                    System.out.printf("Kết quả: %s\n", result.trim());
                }

            } else {
                String invalidInput = scanner.next();
                System.out.printf("Lỗi: '%s' không phải là số. Vui lòng nhập lại!\n", invalidInput);
            }
        }

        scanner.close();
    }
}