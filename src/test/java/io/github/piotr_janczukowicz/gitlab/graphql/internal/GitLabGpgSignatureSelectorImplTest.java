package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGpgSignatureSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"gpgKeyPrimaryKeyid\":\"x\"" + "," + "\"gpgKeyUserEmail\":\"x\"" + ","
                    + "\"gpgKeyUserName\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
                    + "\"user\":{\"active\": true}" + "," + "\"verificationStatus\":\"UNVERIFIED\"" + "}";

    private static List<Object> readWithArguments(final GitLabGpgSignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.gpgKeyPrimaryKeyid());
        values.add(selector.gpgKeyUserEmail());
        values.add(selector.gpgKeyUserName());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.verificationStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGpgSignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGpgSignatureSelectorImpl::new, GitLabGpgSignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", 1.5, true, GitLabVerificationStatus.UNVERIFIED);
    }
}
