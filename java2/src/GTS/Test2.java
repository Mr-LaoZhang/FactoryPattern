// package GTS;

// import java.util.Timer;
// import java.util.TimerTask;

// public class Test2 {
//     private int limitSec;
//     private int curSec;

//     public Test2(int limitSec) throws InterruptedException {
//         this.limitSec = limitSec;
//         this.curSec = limitSec;
//         System.out.println("count down from " + limitSec + " s ");
//         Timer timer = new Timer();
//         timer.schedule(new TimerTask() {
//             public void run() {
//                 System.out.println("Time remians " + --curSec + " s");
//             }
//         }, 0, 1000);
//         try {
//             Thread.sleep((long) limitSec * 1000);
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }
//         timer.cancel();
//         System.out.println("Time is out!");
//     }

//     public static void main(String[] args) throws InterruptedException {
//         Test2 test2 = new Test2(5);

//     }
// }
package GTS;

import java.util.Timer;
import java.util.TimerTask;

public class Test2 {
    private int limitSec;
    private int curSec;

    // 初始化方法
    public void initialize(int limitSec) {
        this.limitSec = limitSec;
        this.curSec = limitSec;
    }

    // 倒计时方法
    public void startCountdown() throws InterruptedException {
        System.out.println("count down from " + limitSec + " s ");
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("Time remains " + --curSec + " s");
            }
        }, 0, 1000);

        try {
            Thread.sleep((long) limitSec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        timer.cancel();
        System.out.println("Time is out!");
    }

    public static void main(String[] args) throws InterruptedException {
        Test2 test2 = new Test2();
        test2.initialize(5);
        test2.startCountdown();
    }
}