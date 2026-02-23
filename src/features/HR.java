package features;

public interface HR {
	public String company();
	public default String role() {
		return "Human Resource";
	}
	public default void attendance() {
		System.out.println("Hr team attendance must be 75%");
	}
	public static void location() {
		System.out.println("bangloore");
	}

}
