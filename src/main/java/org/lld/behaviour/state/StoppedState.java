package org.lld.behaviour.state;

public class StoppedState implements State{
    @Override
    public void pressPlay(AudioPlayer player) {
        System.out.println("Playing the Audio");
        player.setState(new PlayingState());
    }

    @Override
    public void pressStop(AudioPlayer player) {
        System.out.println("Already Stopped");
    }
}
