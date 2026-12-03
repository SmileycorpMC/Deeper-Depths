package com.deeperdepths.client.entity.warden;

import com.deeperdepths.common.entities.EntityWarden;
import mod.azure.azurelib.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.animation.play_behavior.AzPlayBehaviors;

public class WardenAnimationDispatcher
{
    private static final AzCommand IDLE_COMMAND = AzCommand.create("locomotion", "idle", AzPlayBehaviors.LOOP);

    private static final AzCommand WALK_COMMAND = AzCommand.create("locomotion", "walking", AzPlayBehaviors.LOOP);

    private static final AzCommand RUN_COMMAND = AzCommand.create("locomotion", "run_wip2", AzPlayBehaviors.LOOP);

    private static final AzCommand ATTACK_COMMAND = AzCommand.create("action", "attack", AzPlayBehaviors.PLAY_ONCE);
    private static final AzCommand EMERGING_COMMAND = AzCommand.create("action", "emerge", AzPlayBehaviors.PLAY_ONCE);
    private static final AzCommand SNIFF_COMMAND = AzCommand.create("action", "sniffing", AzPlayBehaviors.PLAY_ONCE);
    private static final AzCommand ROAR_COMMAND = AzCommand.create("action", "roaring", AzPlayBehaviors.PLAY_ONCE);
    private static final AzCommand SONIC_BOOM_COMMAND = AzCommand.create("action", "sonic_boom", AzPlayBehaviors.PLAY_ONCE);



    private static final AzCommand DEATH_COMMAND = AzCommand.create("base_controller", "death", AzPlayBehaviors.HOLD_ON_LAST_FRAME);

    private static final AzCommand SENSE_COMMAND = AzCommand.create("sense", "sensing", AzPlayBehaviors.PLAY_ONCE);

    private final EntityWarden warden;

    public WardenAnimationDispatcher(EntityWarden animatable)
    { this.warden = animatable; }

    public void idle() {IDLE_COMMAND.sendForEntity(warden);}

    public void walk() {WALK_COMMAND.sendForEntity(warden);}

    public void run() {RUN_COMMAND.sendForEntity(warden);}

    public void attack() {ATTACK_COMMAND.sendForEntity(warden);}
    public void emerge() {EMERGING_COMMAND.sendForEntity(warden);}
    public void sniff() {SNIFF_COMMAND.sendForEntity(warden);}
    public void roar() {ROAR_COMMAND.sendForEntity(warden);}
    public void sonic_boom() {SONIC_BOOM_COMMAND.sendForEntity(warden);}

    public void sense() {SENSE_COMMAND.sendForEntity(warden);}

    public void death() {DEATH_COMMAND.sendForEntity(warden);}
}