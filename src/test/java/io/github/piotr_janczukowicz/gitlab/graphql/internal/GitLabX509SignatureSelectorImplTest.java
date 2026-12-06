package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509CertificateSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabX509SignatureSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
                    + "\"user\":{\"active\": true}" + "," + "\"verificationStatus\":\"UNVERIFIED\"" + ","
                    + "\"x509Certificate\":{\"certificateStatus\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabX509SignatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.verificationStatus());
        values.add(selector.x509Certificate(GitLabX509CertificateSelector::certificateStatus));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabX509SignatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabX509SignatureSelectorImpl::new, GitLabX509SignatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1.5, true, GitLabVerificationStatus.UNVERIFIED, "x");
    }
}
