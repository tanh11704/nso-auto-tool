package nso.poc.worker;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.net.spi.InetAddressResolver;
import java.net.spi.InetAddressResolverProvider;
import java.util.stream.Stream;

/**
 * DNS audit + deny (JDK 18+ SPI, registered via META-INF/services in the worker jar).
 * Only "localhost" resolves (to loopback); everything else is recorded and fails with UnknownHostException.
 */
public final class AuditResolverProvider extends InetAddressResolverProvider {
    @Override
    public InetAddressResolver get(Configuration configuration) {
        return new InetAddressResolver() {
            @Override
            public Stream<InetAddress> lookupByName(String host, LookupPolicy policy) throws UnknownHostException {
                if ("localhost".equalsIgnoreCase(host)) {
                    return Stream.of(InetAddress.getLoopbackAddress());
                }
                NetAudit.record("dns", "lookupByName", host);
                throw new UnknownHostException("DNS disabled by NSO PoC offline harness");
            }

            @Override
            public String lookupByAddress(byte[] addr) throws UnknownHostException {
                NetAudit.record("dns", "lookupByAddress", java.util.Arrays.toString(addr));
                throw new UnknownHostException("reverse DNS disabled by NSO PoC offline harness");
            }
        };
    }

    @Override
    public String name() {
        return "nso-poc-audit-resolver";
    }
}
