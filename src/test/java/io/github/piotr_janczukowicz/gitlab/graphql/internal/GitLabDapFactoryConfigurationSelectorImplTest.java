package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryAutoReviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autoReview\":{\"available\": true}" + "," + "\"content\":\"x\""
            + "," + "\"defaultBranch\":\"x\"" + "," + "\"errors\":[{\"code\": \"x\"}]" + "," + "\"exists\":true" + ","
            + "\"lastCommitId\":\"x\"" + "," + "\"lastSync\":{\"adoptedStages\": [\"x\"]}" + "," + "\"path\":\"x\""
            + "," + "\"warnings\":[{\"code\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoReview(GitLabDapFactoryAutoReviewSelector::available));
        values.add(selector.content());
        values.add(selector.defaultBranch());
        values.add(selector.errors(GitLabDapFactoryValidationMessageSelector::code));
        values.add(selector.exists());
        values.add(selector.lastCommitId());
        values.add(selector.lastSync(GitLabDapFactorySyncResultSelector::adoptedStages));
        values.add(selector.path());
        values.add(selector.warnings(GitLabDapFactoryValidationMessageSelector::code));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryConfigurationSelectorImpl::new,
                GitLabDapFactoryConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", List.of("x"), true, "x", List.of("x"), "x", List.of("x"));
    }
}
