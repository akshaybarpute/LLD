package org.lld.behaviour.state;

public class PlayingState implements State{
    @Override
    public void pressPlay(AudioPlayer player) {
        System.out.println("Pausing the Audio");
        player.setState(new PausedState());
    }

    @Override
    public void pressStop(AudioPlayer player) {
        System.out.println("Stopping the Audio");
        player.setState(new StoppedState());
    }
}
