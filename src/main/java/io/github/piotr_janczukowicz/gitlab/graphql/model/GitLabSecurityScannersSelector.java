package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabSecurityScannersSelector {

    List<GitLabSecurityScannerType> available();

    List<GitLabSecurityScannerType> enabled();

    List<GitLabSecurityScannerType> pipelineRun();
}
