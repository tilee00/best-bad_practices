package com.example.aop;

import com.example.aop.service.ExchangeRateService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableCaching
public class AopApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopApplication.class, args);
	}

//	@Bean
//	CommandLineRunner run(ExchangeRateService service) {
//		return args -> {
//			long t1 = System.currentTimeMillis();
//			System.out.println("Call 1: " + service.getRate("USD", "MYR")
//					+ " (" + (System.currentTimeMillis() - t1) + " ms)");
//
//			long t2 = System.currentTimeMillis();
//			System.out.println("Call 2: " + service.getRate("USD", "MYR")
//					+ " (" + (System.currentTimeMillis() - t2) + " ms)");
//
//			long t3 = System.currentTimeMillis();
//			System.out.println("Call 3: " + service.getRate("USD", "SGD")
//					+ " (" + (System.currentTimeMillis() - t3) + " ms)");
//		};
//	}

//	@Bean
//    CommandLineRunner run(FlakyService service) {
//		return args -> {
//			// Case 1: Fails twice, succeeds on 3rd attempt
//			service.reset();
//			System.out.println("Result 1: " + service.work(2));
//			System.out.println("Calls 1: " + service.getCalls());
//
//			// Case 2: Fails all 3 attempts, rethrows RuntimeException
//			service.reset();
//			try {
//				service.work(5);
//			} catch (RuntimeException ex) {
//				System.out.println("Result 2 caught: " + ex.getMessage());
//				System.out.println("Calls 2: " + service.getCalls());
//			}
//		};
//	}

}
