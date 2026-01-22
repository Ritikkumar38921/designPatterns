package com.act21.hyperform3.designPattern;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface PaymentStrategy {
	void processPayment();
}

class AmazonPayment implements PaymentStrategy {

	@Override
	public void processPayment() {
		System.out.println("Processing Amazon payment...");
	}

}

class PayPalPayment implements PaymentStrategy {

	@Override
	public void processPayment() {
		System.out.println("Processing Paypal payment...");
	}

}

class PaymentStrategyFactory {

	private static final Map<String, Supplier<PaymentStrategy>> registry = new HashMap();

	static {
		registry.put("AMAZON", AmazonPayment::new);
		registry.put("PAYPAL", PayPalPayment::new);
	}

	public static void register(String type, Supplier<PaymentStrategy> supplier) {
		registry.put(type, supplier);
	}

	public static PaymentStrategy create(String type) {
		Supplier<PaymentStrategy> supplier = registry.get(type);
		if (supplier == null) {
			throw new IllegalArgumentException("Unknown payment type");
		}
		return supplier.get();
	}
}

class PaymentProcessor {

	private PaymentStrategy paymentStrategy;

	public PaymentProcessor(PaymentStrategy paymentStrategy) {
		this.paymentStrategy = paymentStrategy;
	}

	public void process() {
		paymentStrategy.processPayment();
	}

}

public class StrategyDesignPattern {

	public static void main(String[] args) {

		PaymentStrategy amazonPayePaymentStrategy = PaymentStrategyFactory.create("AMAZON");
		PaymentProcessor amazonPaymentProcessor = new PaymentProcessor(amazonPayePaymentStrategy);
		amazonPaymentProcessor.process();

		PaymentStrategy paypalPaymentStrategy = PaymentStrategyFactory.create("PAYPAL");
		PaymentProcessor paypalPaymentProcessor = new PaymentProcessor(paypalPaymentStrategy);
		paypalPaymentProcessor.process();
	}

}
