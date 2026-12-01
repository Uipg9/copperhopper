package dev.brian.copperhopper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CooldownRuleTest {
	@Test
	void vanillaTransferCooldownIsDoubled() {
		assertEquals(16, CooldownRule.copperCooldown(8));
	}

	@Test
	void chainedHopperOffsetIsKeptNotDoubled() {
		// Vanilla 26.3 sets 8 - k (k = 1 if the receiver already ticked this game tick). The offset is a
		// one-tick correction, so the copper value is 16 - k, not (8 - k) * 2.
		assertEquals(15, CooldownRule.copperCooldown(7));
		assertEquals(16, CooldownRule.copperCooldown(8 - 0));
	}

	@Test
	void everyPositiveVanillaValueKeepsItsDistanceFromTheFullCooldown() {
		for (int c = 1; c <= CooldownRule.VANILLA_COOLDOWN; c++) {
			assertEquals(CooldownRule.COPPER_COOLDOWN - (CooldownRule.VANILLA_COOLDOWN - c), CooldownRule.copperCooldown(c));
		}
	}

	@Test
	void resetAndUnsetValuesPassThrough() {
		assertEquals(0, CooldownRule.copperCooldown(0));
		assertEquals(-1, CooldownRule.copperCooldown(-1));
	}
}
