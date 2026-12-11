package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiProjectVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiVariableSecretsMigrationCandidateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"defaultBranch\":\"x\"" + "," + "\"jobNames\":[\"x\"]" + ","
            + "\"reasons\":[{\"kind\": \"SECRET_DETECTION_RULE\"}]" + "," + "\"variable\":{\"description\": \"x\"}"
            + "}";

    private static List<Object> readWithArguments(
            final GitLabCiVariableSecretsMigrationCandidateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.defaultBranch());
        values.add(selector.jobNames());
        values.add(selector.reasons(GitLabCiVariablePotentialSecretReasonSelector::kind));
        values.add(selector.variable(GitLabCiProjectVariableSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiVariableSecretsMigrationCandidateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiVariableSecretsMigrationCandidateSelectorImpl::new,
                GitLabCiVariableSecretsMigrationCandidateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of("x"),
                        List.of(GitLabCiVariablePotentialSecretReasonKind.SECRET_DETECTION_RULE),
                        "x");
    }
}
