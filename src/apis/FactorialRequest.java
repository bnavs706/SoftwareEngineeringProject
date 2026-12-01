package apis;

public class FactorialRequest {

    private String inputSource;
    private String outputDestination;
    private String inputResultDelimiter;
    private String resultDelimiter;
    private boolean useDefaultDelimiters;

    private InputSource inputSourceObject;
    private OutputDestination outputDestinationObject;

    public FactorialRequest(
            String inputSource,
            String outputDestination,
            String inputResultDelimiter,
            String resultDelimiter,
            boolean useDefaultDelimiters) {

        this.inputSource = inputSource;
        this.outputDestination = outputDestination;
        this.inputResultDelimiter = inputResultDelimiter;
        this.resultDelimiter = resultDelimiter;
        this.useDefaultDelimiters = useDefaultDelimiters;

        this.inputSourceObject = new InputSource(inputSource);
        this.outputDestinationObject =
            new OutputDestination(outputDestination);
    }

    public FactorialRequest(
            InputSource inputSource,
            OutputDestination outputDestination) {

        this.inputSource = "memory";
        this.outputDestination = "memory";
        this.inputResultDelimiter = null;
        this.resultDelimiter = null;
        this.useDefaultDelimiters = true;

        this.inputSourceObject = inputSource;
        this.outputDestinationObject = outputDestination;
    }

    public String getInputSource() {
        return inputSource;
    }

    public String getOutputDestination() {
        return outputDestination;
    }

    public String getInputResultDelimiter() {
        return inputResultDelimiter;
    }

    public String getResultDelimiter() {
        return resultDelimiter;
    }

    public boolean isUseDefaultDelimiters() {
        return useDefaultDelimiters;
    }

    public InputSource getInputSourceObject() {
        return inputSourceObject;
    }

    public OutputDestination getOutputDestinationObject() {
        return outputDestinationObject;
    }
}