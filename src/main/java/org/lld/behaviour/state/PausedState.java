package org.lld.behaviour.state;

public class PausedState implements State{
    @Override
    public void pressPlay(AudioPlayer player) {
        System.out.println("Playing Audio");
        player.setState(new PlayingState());
    }

    @Override
    public void pressStop(AudioPlayer player) {
        System.out.println("Stopping the Audio");
        player.setState(new StoppedState());
    }
}
