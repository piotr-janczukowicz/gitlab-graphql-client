package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabKasSelectorImplTest {

    private static final String RESPONSE = "{" + "\"enabled\":true" + "," + "\"externalK8sProxyUrl\":\"x\"" + ","
            + "\"externalUrl\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabKasSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabled());
        values.add(selector.externalK8sProxyUrl());
        values.add(selector.externalUrl());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabKasSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabKasSelectorImpl::new, GitLabKasSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x");
    }
}
