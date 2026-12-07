package champollion;

public class ServicePrevu {
	private final UE ue;
	private final int volumeCM;
	private final int volumeTD;
	private final int volumeTP;

	public ServicePrevu(UE ue,int volumeCM	,int volumeTD  ,int volumeTP){

		this.ue=ue;
		this.volumeCM=volumeCM;
		this.volumeTD=volumeTD;
		this.volumeTP=volumeTP;
	}

	public UE getUE(){
		return ue;
	}

	public int getVolumeCM(){
		return volumeCM;
		
	}
	public int getVolumeTD(){
		return volumeTD;
		
	}
	public int getVolumeTP(){
		return volumeTP;
		
	}
}
