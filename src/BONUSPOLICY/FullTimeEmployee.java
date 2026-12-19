package BONUSPOLICY;

public class FullTimeEmployee extends Employee implements BonusPolicy {

	public FullTimeEmployee(String name, double baseSalary) {
		super(name, baseSalary);
		
	}

	@Override
	public double calculateBonus(double salary) {
		return salary*0.10;
	}

	@Override
	double calculateTotalSalary() {
		return this.getBaseSalary()+this.calculateBonus(getBaseSalary());
	}

}
