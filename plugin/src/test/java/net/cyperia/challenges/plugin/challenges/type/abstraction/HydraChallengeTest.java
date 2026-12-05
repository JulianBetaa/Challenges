package net.cyperia.challenges.plugin.challenges.type.abstraction;

import org.bukkit.entity.Creeper;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Zombie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HydraChallengeTest {

  @Test
  void aCreeperExplodingAtAPlayerCounts() {
    Player player = mock(Player.class);
    Creeper creeper = mock(Creeper.class);
    when(creeper.getTarget()).thenReturn(player);

    assertSame(player, HydraChallenge.explodingAt(creeper));
  }

  @Test
  void aCreeperWithoutAPlayerTargetDoesNot() {
    Creeper idle = mock(Creeper.class);
    Creeper atWolf = mock(Creeper.class);
    when(atWolf.getTarget()).thenReturn(mock(Wolf.class));

    assertNull(HydraChallenge.explodingAt(idle));
    assertNull(HydraChallenge.explodingAt(atWolf));
  }

  @Test
  void otherExplodingEntitiesDoNot() {
    assertNull(HydraChallenge.explodingAt(mock(Zombie.class)));
  }

}
