package enums;

public enum DominanceRank {
    α,β,γ,δ,ε,ζ,η,θ,ι,κ,λ,μ,ν,ξ,ο,π,ρ,ς,σ,τ,υ,φ,χ,ψ,ω;

    public DominanceRank getLowerRank() {
        DominanceRank[] values = values();
        int nextIndex = this.ordinal()+1;
        if (nextIndex < values.length) {
            return values[nextIndex];
        } else {
            return this;
        }
    }
}