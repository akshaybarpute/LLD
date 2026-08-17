package org.lld.behaviour.state;

public class AudioPlayer {
    private State state;

    public AudioPlayer(){
        this.state=new StoppedState();
    }

    public void setState(State state){
        this.state=state;
    }

    public void pressPlay(){
        this.state.pressPlay(this);
    }

    public void pressStop(){
        this.state.pressStop(this);
    }
}
