package PoolGame.config;

/** Builds PocketReader. */
public class PocketReaderFactory implements ReaderFactory{

    /**
     * Builds a PocketReader.
     *
     * @return pocket reader
     */
    @Override
    public Reader buildReader()  {
        return new PocketReader();
    };
}
