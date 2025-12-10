package hhlsdfjsefojl.pristinehydraulics.block.entity;

public class FluidNode {
    int capacity = 1_000000;
    int fluid_amount = 0;
    int flow_rate = 0;
    int max_flow_rate = capacity/2;

    public FluidNode(){

    }

    public FluidNode(int capacity, int max_flow_rate){
        this.capacity = capacity;
        this.max_flow_rate = max_flow_rate;
    }

    public float getPressure(){
        return fluid_amount / capacity;
    }

    // "before" is functionally identical to "after", it just matters that it's consistent.
    public void updateFlow(FluidNode[] before, FluidNode[] after){

    }
}
