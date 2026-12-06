package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSshSignatureSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"key\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"keyFingerprintSha256\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
                    + "\"user\":{\"active\": true}" + "," + "\"verificationStatus\":\"UNVERIFIED\"" + "}";

    private static List<Object> readWithArguments(final GitLabSshSignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.key(GitLabKeySelector::createdAt));
        values.add(selector.keyFingerprintSha256());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.verificationStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSshSignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSshSignatureSelectorImpl::new, GitLabSshSignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1.5,
                        true,
                        GitLabVerificationStatus.UNVERIFIED);
    }
}
