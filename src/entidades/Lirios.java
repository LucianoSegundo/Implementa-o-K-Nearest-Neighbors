package entidades;

public class Lirios {
	
	private Double sepalLen;
	private Double sepalWId;
	private Double petalLen;
	private Double petalWid;
	private String calsse;
	private String calsseDescoberta;
	
	public Lirios(Double sepalLen, Double sepalWId, Double petalLen, Double petalWid, String calsse) {
		super();
		this.sepalLen = sepalLen;
		this.sepalWId = sepalWId;
		this.petalLen = petalLen;
		this.petalWid = petalWid;
		this.calsse = calsse;
	}

	public Double getSepalLen() {
		return sepalLen;
	}


	public void setSepalLen(Double sepalLen) {
		this.sepalLen = sepalLen;
	}


	public Double getSepalWId() {
		return sepalWId;
	}


	public void setSepalWId(Double sepalWId) {
		this.sepalWId = sepalWId;
	}


	public Double getPetalLen() {
		return petalLen;
	}


	public void setPetalLen(Double petalLen) {
		this.petalLen = petalLen;
	}


	public Double getPetalWid() {
		return petalWid;
	}


	public void setPetalWid(Double petalWid) {
		this.petalWid = petalWid;
	}


	public String getCalsse() {
		return calsse;
	}


	public void setCalsse(String calsse) {
		this.calsse = calsse;
	}


	public String getCalsseDescoberta() {
		return calsseDescoberta;
	}


	public void setCalsseDescoberta(String calsseDescoberta) {
		this.calsseDescoberta = calsseDescoberta;
	}
	
}
