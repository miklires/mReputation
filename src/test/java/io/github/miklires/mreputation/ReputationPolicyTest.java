package io.github.miklires.mreputation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ReputationPolicyTest {
 private final ReputationPolicy p=new ReputationPolicy(500,0,1000,500,1);
 @Test void clampsBounds(){assertEquals(0,p.change(5,-20));assertEquals(1000,p.set(2000));}
 @Test void limitsPositiveGainAboveThreshold(){assertEquals(501,p.change(500,50));}
 @Test void allowsFullRecoveryBelowThreshold(){assertEquals(490,p.change(450,40));}
 @Test void extremeDeltasCannotWrapAround(){assertEquals(0,p.change(5,Integer.MIN_VALUE));assertEquals(1000,p.change(499,Integer.MAX_VALUE));}
 @Test void widenedVoteTotalsClampInsteadOfWrapping(){
  var fullRange=new ReputationPolicy(0,Integer.MIN_VALUE,Integer.MAX_VALUE,0,1);
  assertEquals(Integer.MAX_VALUE,fullRange.set((long)Integer.MAX_VALUE+100));
  assertEquals(Integer.MIN_VALUE,fullRange.set((long)Integer.MIN_VALUE-100));
 }
 @Test void thresholdIsKeptInsideBounds(){assertEquals(1000,new ReputationPolicy(500,0,1000,5000,1).positiveThreshold());}
}
