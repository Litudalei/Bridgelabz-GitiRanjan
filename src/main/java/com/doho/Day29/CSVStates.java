package com.doho.Day29;

public class CSVStates {
    private int srNo;
    private String stateName;
    private int tin;
    private String stateCode;

    public CSVStates(int srNo, String stateName, int tin, String stateCode) {
        this.srNo = srNo;
        this.stateName = stateName;
        this.tin = tin;
        this.stateCode = stateCode;
    }

    public int getSrNo() {
        return srNo;
    }

    public String getStateName() {
        return stateName;
    }

    public int getTin() {
        return tin;
    }

    public String getStateCode() {
        return stateCode;
    }

    @Override
    public String toString() {
        return "CSVStates{" +
                "srNo=" + srNo +
                ", stateName='" + stateName + '\'' +
                ", tin=" + tin +
                ", stateCode='" + stateCode + '\'' +
                '}';
    }
}

