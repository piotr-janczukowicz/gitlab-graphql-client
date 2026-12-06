package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyProxyPackagesSettingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enabled\":true" + "," + "\"mavenExternalRegistryUrl\":\"x\"" + ","
            + "\"mavenExternalRegistryUsername\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyProxyPackagesSettingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabled());
        values.add(selector.mavenExternalRegistryUrl());
        values.add(selector.mavenExternalRegistryUsername());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyProxyPackagesSettingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyProxyPackagesSettingSelectorImpl::new,
                GitLabDependencyProxyPackagesSettingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x");
    }
}
