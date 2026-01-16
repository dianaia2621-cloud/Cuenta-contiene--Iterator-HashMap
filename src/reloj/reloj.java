package reloj;

public class reloj {
	private int reloj;

	public reloj() {
		this.reloj =0;
	}

	
	
	public int getReloj() {
		return reloj;
	}

	public void setReloj(int reloj) {
		this.reloj = reloj;
	}



	@Override
	public String toString() {
		return "reloj [reloj=" + reloj + "]";
	}
}