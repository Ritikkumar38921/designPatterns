package com.act21.hyperform3.designPattern;

import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import javax.swing.plaf.synth.SynthStyleFactory;

abstract class Approve {

	protected Approve nextApprover;

	public void setNextApprover(Approve nextApprover) {
		this.nextApprover = nextApprover;
	}

	abstract void processLeaveRequest(int leaves);

}

class Superviser extends Approve {

	@Override
	void processLeaveRequest(int leaves) {
		if (leaves < 3) {
			System.out.println("Processed By Supervisor");
		} else {
			this.nextApprover.processLeaveRequest(leaves);
		}
	}

}

class Manager extends Approve {

	@Override
	void processLeaveRequest(int leaves) {
		if (leaves < 6) {
			System.out.println("Processed by Manager");
		} else {
			this.nextApprover.processLeaveRequest(leaves);
		}
	}

}

class Director extends Approve {

	@Override
	void processLeaveRequest(int leaves) {
		System.out.println("Processed by Director");
	}

}

public class ChainOfResponsibility {

	public static void main(String... args) {
		
		Superviser superviser = new Superviser();
		Manager manager = new Manager();
		Director director = new Director();
		
		superviser.setNextApprover(manager);
		manager.setNextApprover(director);
		
		superviser.processLeaveRequest(10);
		superviser.processLeaveRequest(2);
		superviser.processLeaveRequest(5);
		
	}

}
