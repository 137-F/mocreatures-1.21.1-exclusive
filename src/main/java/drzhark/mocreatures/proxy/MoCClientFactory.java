/*
 * GNU GENERAL PUBLIC LICENSE Version 3
 */
package drzhark.mocreatures.proxy;

/**
 * Isolated factory for instantiating {@link MoCProxyClient} so dedicated servers
 * never resolve client-only class references during {@link drzhark.mocreatures.MoCreatures} loading.
 */
public final class MoCClientFactory {

    private MoCClientFactory() {
    }

    public static MoCProxy create() {
        return new MoCProxyClient();
    }
}
