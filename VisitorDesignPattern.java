package com.act21.hyperform3.designPattern;

abstract class Visitor {
	abstract void visit(ChildPatient childPatient);

	abstract void visit(AdultPatient adultPatient);

	abstract void visit(SeniorPatient seniorPatient);
}

class DiagonuesVisitor extends Visitor {

	@Override
	void visit(ChildPatient childPatient) {
		System.out.println("DiagonuesVisitor for child");
	}

	@Override
	void visit(AdultPatient adultPatient) {
		System.out.println("DiagonuesVisitor for adult");
	}

	@Override
	void visit(SeniorPatient seniorPatient) {
		System.out.println("DiagonuesVisitor for senior");
	}

}

class HealthReportVisitor extends Visitor {

	@Override
	void visit(ChildPatient childPatient) {
		System.out.println("HealthReportVisitor for child");
	}

	@Override
	void visit(AdultPatient adultPatient) {
		System.out.println("HealthReportVisitor for adult");
	}

	@Override
	void visit(SeniorPatient seniorPatient) {
		System.out.println("HealthReportVisitor for senior");
	}

}

// defiene patient

interface Patient {
	void accept(Visitor visitor);
}

// define patient concrete classes

class ChildPatient implements Patient {

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

}

class AdultPatient implements Patient {

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

}

class SeniorPatient implements Patient {

	@Override
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

}

public class VisitorDesignPattern {

	public static void main(String[] args) {

		Patient[] patients = { new ChildPatient(), new SeniorPatient() };

		HealthReportVisitor healthReportVisitor = new HealthReportVisitor();
		DiagonuesVisitor diagonuesVisitor = new DiagonuesVisitor();

		for (Patient patient : patients) {
			patient.accept(healthReportVisitor);
			patient.accept(diagonuesVisitor);
		}

	}

}
