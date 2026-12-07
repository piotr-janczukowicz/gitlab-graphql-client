package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariablePotentialSecretReasonSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"kind\":\"SECRET_DETECTION_RULE\"" + "," + "\"ruleId\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiVariablePotentialSecretReasonSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.kind());
        values.add(selector.ruleId());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariablePotentialSecretReasonSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariablePotentialSecretReasonSelectorImpl::new,
                GitLabCiVariablePotentialSecretReasonSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabCiVariablePotentialSecretReasonKind.SECRET_DETECTION_RULE, "x", "x");
    }
}
