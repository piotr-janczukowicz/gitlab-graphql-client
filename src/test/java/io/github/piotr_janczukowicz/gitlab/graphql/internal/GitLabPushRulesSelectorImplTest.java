package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPushRulesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"authorEmailRegex\":\"x\"" + "," + "\"branchNameRegex\":\"x\"" + ","
            + "\"commitCommitterCheck\":true" + "," + "\"commitCommitterNameCheck\":true" + ","
            + "\"commitMessageNegativeRegex\":\"x\"" + "," + "\"commitMessageRegex\":\"x\"" + ","
            + "\"denyDeleteTag\":true" + "," + "\"fileNameRegex\":\"x\"" + "," + "\"maxFileSize\":1" + ","
            + "\"memberCheck\":true" + "," + "\"preventSecrets\":true" + "," + "\"rejectNonDcoCommits\":true" + ","
            + "\"rejectUnsignedCommits\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPushRulesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authorEmailRegex());
        values.add(selector.branchNameRegex());
        values.add(selector.commitCommitterCheck());
        values.add(selector.commitCommitterNameCheck());
        values.add(selector.commitMessageNegativeRegex());
        values.add(selector.commitMessageRegex());
        values.add(selector.denyDeleteTag());
        values.add(selector.fileNameRegex());
        values.add(selector.maxFileSize());
        values.add(selector.memberCheck());
        values.add(selector.preventSecrets());
        values.add(selector.rejectNonDcoCommits());
        values.add(selector.rejectUnsignedCommits());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPushRulesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPushRulesSelectorImpl::new, GitLabPushRulesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, true, "x", "x", true, "x", 1, true, true, true, true);
    }
}
