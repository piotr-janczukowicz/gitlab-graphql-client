package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCveEnrichmentTypeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cve\":\"x\"" + "," + "\"epssScore\":1.5" + "," + "\"isKnownExploit\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCveEnrichmentTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cve());
        values.add(selector.epssScore());
        values.add(selector.isKnownExploit());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCveEnrichmentTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCveEnrichmentTypeSelectorImpl::new,
                GitLabCveEnrichmentTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1.5, true);
    }
}
