package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralTrialCreditsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"remaining\":1.5" + "," + "\"total\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralTrialCreditsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.remaining());
        values.add(selector.total());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralTrialCreditsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralTrialCreditsSelectorImpl::new,
                GitLabArtifactCentralTrialCreditsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}
