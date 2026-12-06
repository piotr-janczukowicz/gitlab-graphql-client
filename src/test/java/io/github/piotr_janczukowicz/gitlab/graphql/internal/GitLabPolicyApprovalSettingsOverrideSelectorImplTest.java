package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyApprovalSettingsOverrideSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"editPath\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"settings\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyApprovalSettingsOverrideSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.editPath());
        values.add(selector.name());
        values.add(selector.settings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyApprovalSettingsOverrideSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyApprovalSettingsOverrideSelectorImpl::new,
                GitLabPolicyApprovalSettingsOverrideSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitLabJson.of("text"));
    }
}
