package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecretsManagerEnrollmentSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"beta\":true" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabSecretsManagerEnrollmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.beta());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecretsManagerEnrollmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecretsManagerEnrollmentSelectorImpl::new,
                GitLabSecretsManagerEnrollmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x");
    }
}
