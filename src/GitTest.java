import java.util.Scanner;
import java.util.Random;

public class GitTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("欢迎来到石头剪刀布游戏！");

        String[] choices = {"石头", "剪刀", "布"};

        while (true) {
            System.out.println("\n请选择：");
            System.out.println("1. 石头");
            System.out.println("2. 剪刀");
            System.out.println("3. 布");
            System.out.println("4. 退出游戏");
            System.out.print("请输入您的选择（1-4）：");

            int playerChoice = scanner.nextInt();

            if (playerChoice == 4) {
                System.out.println("谢谢游戏，再见！");
                break;
            }

            if (playerChoice < 1 || playerChoice > 4) {
                System.out.println("无效选择，请重新输入！");
                continue;
            }

            // 玩家选择（转换为数组索引）
            int playerIndex = playerChoice - 1;
            String playerSelection = choices[playerIndex];

            // 计算机随机选择
            int computerIndex = random.nextInt(3);
            String computerSelection = choices[computerIndex];

            System.out.println("\n您选择了：" + playerSelection);
            System.out.println("计算机选择了：" + computerSelection);

            // 判断胜负
            String result = determineWinner(playerIndex, computerIndex);
            System.out.println(result);
        }

        scanner.close();
    }

    // 判断胜负的方法
    public static String determineWinner(int player, int computer) {
        if (player == computer) {
            return "平局！";
        }

        // 玩家获胜的情况
        if ((player == 0 && computer == 1) ||   // 石头胜剪刀
                (player == 1 && computer == 2) ||   // 剪刀胜布
                (player == 2 && computer == 0)) {   // 布胜石头
            return "恭喜您获胜！";
        } else {
            return "计算机获胜！";
        }
    }
}
