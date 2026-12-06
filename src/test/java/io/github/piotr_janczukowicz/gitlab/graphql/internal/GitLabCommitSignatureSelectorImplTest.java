package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGpgSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCommitSignatureSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
                    + "\"verificationStatus\":\"UNVERIFIED\"" + "," + "\"__typename\":\"GpgSignature\"" + "}";

    private static List<Object> readWithArguments(final GitLabCommitSignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.verificationStatus());
        values.add(selector.on(GitLabGpgSignatureSelector.class, GitLabGpgSignatureSelector::commitSha));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCommitSignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCommitSignatureSelectorImpl::new,
                GitLabCommitSignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1.5, GitLabVerificationStatus.UNVERIFIED, "x");
    }
}
