package FestRegistration;

public class Participant {
	private String participantId;
	private String name;
	private String college;
	private String event;
	private int fee;
	
	public Participant(String participantId,String name,String college,String event,int fee) {
		this.participantId = participantId;
		this.name = name;
		this.college = college;
		this.event = event;
		this.fee = fee;
	}
	
	public String getParticipantId() {
		return participantId;
	}
	
	public String getName() {
		return name;
	}
	
	public String getCollege() {
		return college;
	}
	
	public String getEvent() {
		return event;
	}
	
	public int getFee() {
		return fee;
	}
	
	@Override
	public String toString() {
		return String.format("%-9s | %-16s | %-28s | %-7s | Rs.%d",
                participantId, name, college, event, fee);
	}
	
}
