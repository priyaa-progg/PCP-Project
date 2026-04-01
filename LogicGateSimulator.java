import java.util.*;

interface Gate {
    boolean getOutput();
}

// Represents a simple input signal (True/High or False/Low)
class InputSignal implements Gate {
    private boolean value;

    public InputSignal(boolean value) {
        this.value = value;
    }

    public void setValue(boolean value) {
        this.value = value;
    }

    @Override
    public boolean getOutput() {
        return value;
    }
}

// AND Gate: Returns true only if both inputs are true
class AndGate implements Gate {
    private Gate input1;
    private Gate input2;

    public AndGate(Gate in1, Gate in2) {
        this.input1 = in1;
        this.input2 = in2;
    }

    @Override
    public boolean getOutput() {
        return input1.getOutput() && input2.getOutput();
    }
}

// OR Gate: Returns true if at least one input is true
class OrGate implements Gate {
    private Gate input1;
    private Gate input2;

    public OrGate(Gate in1, Gate in2) {
        this.input1 = in1;
        this.input2 = in2;
    }

    @Override
    public boolean getOutput() {
        return input1.getOutput() || input2.getOutput();
    }
}

// NOT Gate: Inverts the input signal
class NotGate implements Gate {
    private Gate input;

    public NotGate(Gate in) {
        this.input = in;
    }

    @Override
    public boolean getOutput() {
        return !input.getOutput();
    }
}

// Main class to simulate a circuit
public class LogicGateSimulator {
    public static void main(String[] args) {
        // 1. Setup Input Signals
        InputSignal A = new InputSignal(true);
        InputSignal B = new InputSignal(false);

        // 2. Build an XOR Circuit manually: (A AND NOT B) OR (NOT A AND B)
        Gate notA = new NotGate(A);
        Gate notB = new NotGate(B);
        
        Gate branch1 = new AndGate(A, notB); // A AND !B
        Gate branch2 = new AndGate(notA, B); // !A AND B
        
        Gate xorGate = new OrGate(branch1, branch2);

        // 3. Run Simulation and Print Results
        System.out.println("--- Logic Gate Simulator ---");
        printState(A, B, xorGate);

        // Change inputs to test the logic
        System.out.println("\nChanging both inputs to TRUE...");
        A.setValue(true);
        B.setValue(true);
        printState(A, B, xorGate);

        System.out.println("\nChanging both inputs to FALSE...");
        A.setValue(false);
        B.setValue(false);
        printState(A, B, xorGate);
    }

    private static void printState(InputSignal a, InputSignal b, Gate resultGate) {
        System.out.println("Input A: " + (a.getOutput() ? "1" : "0"));
        System.out.println("Input B: " + (b.getOutput() ? "1" : "0"));
        System.out.println("XOR Output: " + (resultGate.getOutput() ? "1" : "0"));
    }
}