package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerGkeProvisioningStepSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"instructions\":\"x\"" + "," + "\"languageIdentifier\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerGkeProvisioningStepSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.instructions());
        values.add(selector.languageIdentifier());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerGkeProvisioningStepSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerGkeProvisioningStepSelectorImpl::new,
                GitLabCiRunnerGkeProvisioningStepSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
