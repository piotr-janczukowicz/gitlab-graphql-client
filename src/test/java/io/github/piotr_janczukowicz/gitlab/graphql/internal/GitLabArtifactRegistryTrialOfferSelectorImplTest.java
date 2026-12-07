package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryTrialOfferSelectorImplTest {

    private static final String RESPONSE = "{" + "\"durationDays\":1" + "," + "\"initialCredits\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryTrialOfferSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.durationDays());
        values.add(selector.initialCredits());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryTrialOfferSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryTrialOfferSelectorImpl::new,
                GitLabArtifactRegistryTrialOfferSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1.5);
    }
}
