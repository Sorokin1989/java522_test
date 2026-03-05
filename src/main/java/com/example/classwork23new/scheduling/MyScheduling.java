package com.example.classwork23new.scheduling;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;


@Configuration
public class MyScheduling {

    int count=1;

    //fixedRate -> каждую секунду
    //initialDelay- -> задержка перед выполнением 20 секунд
//    @Scheduled(fixedRate = 1000,initialDelay = 20000)
    //fixedDelay -> каждые n секунд после завершения метода
//    @Scheduled(fixedDelay = 1000,initialDelay = 20000)
//    public void execute() throws InterruptedException {
//
//        if (count==10){
//            return;
//        }
//        System.out.println("Hello World " + count++);
////        Thread.sleep(10000);




//                 * -> секунда(0-59)
//                 * -> минута (0-59)
//                 * -> час (0-23)
//                 * -> день месяца (1-31)
//                 * -> месяц (1-12)
//                 * -> день недели (0-7) вс-0,7

    // * --> любое значение
// , --> несколько значений
    // L последний день месяца послед час итд. посл значение
    //W - ближайшее число
//@Scheduled(cron = "0 0 9-18 * * *")
@Scheduled(cron = "${my.job.time}")
public  void test(){
    System.out.println("Hello World " + count++);
}

}
